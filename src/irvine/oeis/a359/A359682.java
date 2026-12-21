package irvine.oeis.a359;

import irvine.oeis.InverseSequence;
import irvine.oeis.a304.A304818;

/**
 * A359682 Least positive integer whose weakly increasing prime indices have weighted sum (A304818) equal to n.
 * @author Gregory Morse
 */
public class A359682 extends InverseSequence {

  /** Construct the sequence. */
  public A359682() {
    super(0, 0, new A304818());
  }
}
