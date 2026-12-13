package irvine.oeis.a114;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a115.A115873;

/**
 * A114395 Positions where A115873 takes for the first time a value distinct from any of its earlier values.
 * @author Gregory Morse
 */
public class A114395 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A114395() {
    super(1, 1, new A115873(), new HashSet<Z>()::add);
  }
}
