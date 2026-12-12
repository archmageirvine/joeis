package irvine.oeis.a402;

import irvine.oeis.a102.A102476;

/**
 * A402417 a(n) = A402416(A102476(n)) is largest minimal element of cosets of (Z/NZ)*^2 in (Z/NZ)*, where N = A102476(n), (Z/NZ)* is the multiplicative group of integers modulo N and (Z/NZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402417 extends A402416 {

  /** Construct the sequence. */
  public A402417() {
    super(new A102476());
  }
}
