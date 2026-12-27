package irvine.oeis.a296;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a242.A242731;

/**
 * A296603 Number of faces a Johnson solid can have.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A296603 extends FiniteSequence {

  /** Construct the sequence. */
  public A296603() {
    super(1, FINITE, new int[0]);
    final A242731 faces = new A242731();
    final TreeSet<Z> counts = new TreeSet<>();
    Z t;
    while ((t = faces.next()) != null) {
      counts.add(t);
    }
    for (final Z n : counts) {
      add(n);
    }
  }
}
