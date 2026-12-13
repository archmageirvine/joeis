package irvine.oeis.a161;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161895 Write down binary n as a string of 0's and 1's. Consider the runs of 1's (bounded by 0's or by the edge of the string) alternating with the runs of 0's (bounded by 1's or by the edge of the string) in the string. Then, a(n) = the number of positive binary integers that contain the same lengths of runs of 1's as of the runs of 1's in binary n, and contain the same lengths of runs of 0's as of the runs of 0's in binary n.
 * @author Gregory Morse
 */
public class A161895 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161895() {
    super(1, new A000027(), BinaryRunType::count);
  }
}
