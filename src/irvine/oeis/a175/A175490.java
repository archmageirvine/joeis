package irvine.oeis.a175;

import irvine.oeis.transform.CommonBinarySubwordAggregate;

/**
 * A175490 a(n) = Product_{k=1..n} b(k,n), where b(k,n) is the largest positive integer that, when written in binary, occurs as a substring in both binary k and binary n.
 * @author Gregory Morse
 */
public class A175490 extends CommonBinarySubwordAggregate {

  /** Construct the sequence. */
  public A175490() {
    super(Kind.PRODUCT);
  }
}
