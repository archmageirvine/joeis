package irvine.oeis.a332;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a048.A048675;

/**
 * A332822 One part of a 3-way classification of the positive integers. Numbers n for which A048675(n) == 2 (mod 3).
 * @author Gregory Morse
 */
public class A332822 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A332822() {
    super(1, 1, new A048675(), k -> k.mod(3) == 2);
  }
}
