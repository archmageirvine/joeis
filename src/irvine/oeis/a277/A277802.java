package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a004.A004709;
import irvine.oeis.a048.A048798;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277802 The least k &gt; 0 such that k*A004709(n) is a cube.
 * @author Gregory Morse
 */
public class A277802 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277802() {
    super(1, DirectSequence.forceCreate(1, new A048798()), new A004709());
  }
}
