package irvine.oeis.a175;

import irvine.oeis.transform.CommonBinarySubwordAggregate;

/**
 * A175491 a(1)=1. a(n+1) = Sum_{k=1..n} a(b(k,n)), where b(k,n) is the largest positive integer that, when written in binary, occurs as a substring in both binary k and binary n.
 * @author Gregory Morse
 */
public class A175491 extends CommonBinarySubwordAggregate {

  /** Construct the sequence. */
  public A175491() {
    super(Kind.RECURSIVE_SUM);
  }
}
