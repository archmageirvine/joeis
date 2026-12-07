package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111621 n divided by the first lower diagonal of the array in A111618.
 * @author Gregory Morse
 */
public class A111621 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111621() {
    super(2, new A111618(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
