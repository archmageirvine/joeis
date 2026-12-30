package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A118389 Least triangular number T(k) that contains the consecutive digits of n, where T(k) = k*(k+1)/2.
 * @author Gregory Morse
 */
public class A118389 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118389() {
    super(0, new A118388(), k -> Functions.TRIANGULAR.z(k));
  }
}
