package irvine.oeis.a362;

import irvine.math.function.Functions;

/**
 * A362178 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that is a multiple of omega(a(n-1)).
 * @author Gregory Morse
 */
public class A362178 extends A362077 {

  /** Construct the sequence. */
  public A362178() {
    super(Functions.OMEGA, 1);
  }
}
