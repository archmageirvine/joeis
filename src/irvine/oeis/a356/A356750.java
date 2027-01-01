package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A356750 Palindromic odd numbers with an odd number of distinct prime factors.
 * @author Gregory Morse
 */
public class A356750 extends FilterSequence {

  /** Construct the sequence. */
  public A356750() {
    super(1, new A002113(), n -> n.isOdd() && Functions.OMEGA.z(n).isOdd());
  }
}
