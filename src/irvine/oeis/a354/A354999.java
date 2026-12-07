package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354999 a(n) = n divided by the smallest divisor d of n for which A344005(d) = A344005(n), where A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * the smallest positive integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A354999 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354999() {
    super(1, new A354998(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
