package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356861 a(n) is the number of nonzero digits in the product of the first n numbers not divisible by 5.
 * @author Gregory Morse
 */
public class A356861 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356861() {
    super(0, new A356858(), k -> Z.valueOf(k.toString().chars().filter(c -> c != '0').count()));
  }
}
