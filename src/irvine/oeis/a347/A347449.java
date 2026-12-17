package irvine.oeis.a347;

import irvine.math.q.Q;
import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347449 Number of integer partitions of n with reverse-alternating product &gt; 1.
 * @author Gregory Morse
 */
public class A347449 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347449() {
    super(true, false, (q, odd) -> q.compareTo(Q.ONE) > 0);
  }
}
