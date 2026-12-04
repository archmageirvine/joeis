package irvine.oeis.a384;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A384783 The number of unordered factorizations of the n-th powerful number into 1 and prime powers p^e where p is prime and e &gt;= 2 (A025475).
 * prime and e &gt;= 2 (A025475).
 * @author Gregory Morse
 */
public class A384783 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A384783() {
    super(1, new A001694(), PowerfulNumberUtils::factorizations);
  }
}
