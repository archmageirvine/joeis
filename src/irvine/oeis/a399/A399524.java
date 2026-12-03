package irvine.oeis.a399;

import irvine.math.predicate.Predicates;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A399524 Smaller of two successive powerful numbers (A001694) that are both Achilles numbers (A052486).
 * @author Gregory Morse
 */
public class A399524 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A399524() {
    super(1, new A001694(), Predicates.ACHILLES::is);
  }
}
