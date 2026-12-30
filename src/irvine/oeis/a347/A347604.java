package irvine.oeis.a347;

import irvine.oeis.LambdaSequence;

/**
 * A347604 Number of partitions of n^3 into n or more parts.
 * @author Gregory Morse
 */
public class A347604 extends LambdaSequence {

  private static final A347618 ARRAY = new A347618();

  /** Construct the sequence. */
  public A347604() {
    super(0, n -> ARRAY.a(n, 3));
  }
}
