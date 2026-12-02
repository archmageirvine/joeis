package irvine.oeis.a389;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A389955 Even positive numbers that are one less than the square of a perfect power.
 * @author Gregory Morse
 */
public class A389955 extends PairTransformSequence {

  /** Construct the sequence. */
  public A389955() {
    super(1, new A389764(), new A389958(), (n, u, v) -> u.multiply(v));
  }
}
