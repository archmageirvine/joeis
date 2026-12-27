package irvine.oeis.a285;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a204.A204217;

/**
 * A285899 Total number of parts in all partitions of all positive integers &lt;= n into consecutive parts.
 * @author Gregory Morse
 */
public class A285899 extends PartialSumSequence {

  /** Construct the sequence. */
  public A285899() {
    super(1, new A204217());
  }
}
