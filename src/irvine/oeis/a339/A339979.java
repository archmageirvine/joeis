package irvine.oeis.a339;

import irvine.oeis.DivisorBisection.CoreMultiples;
import irvine.oeis.DivisorBisection.Kind;

/**
 * A339979 Coreful Zumkeller numbers: numbers whose set of coreful divisors can be partitioned into two disjoint sets of equal sum.
 * @author Gregory Morse
 */
public class A339979 extends CoreMultiples {

  /** Construct the sequence. */
  public A339979() {
    // A coprime squarefree factor scales all coreful divisors alike.
    super(Kind.COREFUL);
  }
}
