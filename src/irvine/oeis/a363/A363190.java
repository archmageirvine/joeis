package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A363190 Odd powerful numbers (A062739) k such that the next powerful number after k is also odd.
 * @author Gregory Morse
 */
public class A363190 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A363190() {
    super(1, new A001694(), Z::isOdd);
  }
}
