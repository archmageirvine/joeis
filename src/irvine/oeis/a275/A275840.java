package irvine.oeis.a275;

import irvine.oeis.a256.A256450;
import irvine.oeis.a273.A273670;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A275840 a(n) = A273670(n) - A256450(n).
 * @author Gregory Morse
 */
public class A275840 extends PairTransformSequence {

  /** Construct the sequence. */
  public A275840() {
    super(0, new A273670(), new A256450(), (n, u, v) -> u.subtract(v));
  }
}
