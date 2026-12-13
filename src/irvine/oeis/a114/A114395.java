package irvine.oeis.a114;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a115.A115873;

/**
 * A114395
 * @author Gregory Morse
 */
public class A114395 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A114395() {
    super(1, 1, new A115873(), new HashSet<Z>()::add);
  }
}
