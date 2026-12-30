package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.a001.A001462;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A321020 A hybrid of Kolakoski's sequence A000002 and Golomb's sequence A001462: if A001462(n) is odd replace it with 1, if even with 2.
 * @author Gregory Morse
 */
public class A321020 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A321020() {
    super(1, new A001462(), k -> k.isOdd() ? Z.ONE : Z.TWO);
  }
}
