package irvine.oeis.a050;

import irvine.oeis.a025.A025487;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A050357 Number of ordered factorizations with 2 levels of parentheses indexed by prime signatures.
 * @author Sean A. Irvine
 */
public class A050357 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A050357() {
    super(1, new A050356(), new A025487());
  }
}
