package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a332.A332823;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353445 Let f be the completely multiplicative function from the positive integers to the cube roots of unity defined by f(prime(m)) = w^(2^(m-1)), where w is the cube root with positive imaginary part. a(n) is twice the real part of f(n).
 * @author Gregory Morse
 */
public class A353445 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353445() {
    super(1, new A332823(), k -> Z.TWO.subtract(k.square().multiply(3)));
  }
}
