package irvine.oeis.a089;

import irvine.oeis.a086.A086909;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A089019 First nontrivial x satisfying x^2 - 3*y^2 = d^2, where d=A072330(n).
 * @author Gregory Morse
 */
public class A089019 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A089019() {
    super(1, new A086909(), u -> u.divide(2));
  }
}
