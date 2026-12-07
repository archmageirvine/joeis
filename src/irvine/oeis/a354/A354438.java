package irvine.oeis.a354;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A354438 Square array A(n, k), n, k &gt;= 0, read by antidiagonals; the factorial base expansion of A(n, k) is obtained by adding componentwise and reducing modulo their radix the digits of the factorial base expansions of n and k.
 * obtained by adding componentwise and reducing modulo their radix the digits of the factorial base expansions of n
 * and k.
 * @author Gregory Morse
 */
public class A354438 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A354438() {
    super(1, FactorialBaseDigits::modularSum);
  }
}
