package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A088593 a(0)=18; a(n+1) = largest odd factor of 3*a(n)+1; stop when a(n)=1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A088593 extends FiniteSequence {

  /** Construct the sequence. */
  public A088593() {
    super(0, FINITE, 18);
    Z t = a(0);
    while (!Z.ONE.equals(t)) {
      t = t.multiply(3).add(1).makeOdd();
      add(t);
    }
  }
}
