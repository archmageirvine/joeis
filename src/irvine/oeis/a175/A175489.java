package irvine.oeis.a175;

import irvine.oeis.transform.CommonBinarySubwordAggregate;

/**
 * A175489 a(n) = Sum_{k=1..n} b(k,n), where b(k,n) is the largest positive integer that, when written in binary, occurs as a substring in both binary k and binary n.
 * @author Gregory Morse
 */
public class A175489 extends CommonBinarySubwordAggregate {

  /** Construct the sequence. */
  public A175489() {
    super(Kind.SUM);
  }
}
