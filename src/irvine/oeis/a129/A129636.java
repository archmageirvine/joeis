package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.a102.A102363;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A129636 Triangle T(n,k): base-3 digit sum of the Pascal type triangle A102363(n,k).
 * @author Gregory Morse
 */
public class A129636 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A129636() {
    super(0, new A102363(), k -> Functions.DIGIT_SUM.z(3, k));
  }
}
