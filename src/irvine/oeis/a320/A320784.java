package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.a010.A010054;
import irvine.oeis.transform.InverseEulerTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A320784 Negated inverse Euler transform of {-1 if n is a triangular number else 0, n &gt; 0} = -A010054.
 * @author Gregory Morse
 */
public class A320784 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A320784() {
    super(0, new InverseEulerTransform(new SimpleTransformSequence(1, new A010054().skip(1), Z::negate), 0, Z.NEG_ONE), Z::negate);
  }
}
