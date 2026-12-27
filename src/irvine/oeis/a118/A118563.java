package irvine.oeis.a118;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003173;

/**
 * A118563 The set of numbers of the form A003173(n)+1 with odd A003173(n) or of the form 2*(A003173(n)+1) with even A003173(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A118563 extends FiniteSequence {

  /** Construct the sequence. */
  public A118563() {
    super(1, FINITE, new int[0]);
    final A003173 heegner = new A003173();
    final TreeSet<Z> terms = new TreeSet<>();
    Z h;
    while ((h = heegner.next()) != null) {
      terms.add(h.add(1).multiply(h.isEven() ? 2 : 1));
    }
    terms.forEach(this::add);
  }
}
