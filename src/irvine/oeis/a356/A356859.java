package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356859 a(n) is the number of zero digits in the product of the first n numbers not divisible by 5.
 * @author Gregory Morse
 */
public class A356859 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356859() {
    super(new A356858(), n -> Z.valueOf(ZUtils.digitCounts(n)[0]));
  }
}
