package irvine.oeis.a335;

import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.DivisorBisection.Records;
import irvine.oeis.a001.A001694;

/**
 * A335220 Exponential Zumkeller numbers (A335218) whose set of exponential divisors can be partitioned into two disjoint sets of equal sum in a record number of ways.
 * @author Gregory Morse
 */
public class A335220 extends Records {

  /** Construct the sequence. */
  public A335220() {
    // A coprime squarefree factor scales all exponential divisors
    // alike, so the first occurrence of a count is powerful.
    super(new A001694(), Kind.EXPONENTIAL);
  }
}
