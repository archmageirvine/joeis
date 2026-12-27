package irvine.oeis.a192;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a046.A046085;

/**
 * A192322 Negated discriminants of imaginary quadratic number fields whose class group is isomorphic to the Klein 4-group, C2 x C2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A192322 extends FiniteSequence {

  /** Construct the sequence. */
  public A192322() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> discriminants = new TreeSet<>();
    for (final Z d : new A046085().getInitTerms()) {
      final Z disc = d.mod(4) == 3 ? d : d.multiply(4);
      // A group of order 4 is a Klein group iff it has four genera.
      if (Functions.OMEGA.i(disc) == 3) {
        discriminants.add(disc);
      }
    }
    discriminants.forEach(this::add);
  }
}
