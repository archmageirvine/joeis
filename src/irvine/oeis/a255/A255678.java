package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.oeis.a054.A054039;

/**
 * A255678 Smallest number m needing exactly n distinct digits in decimal representation of m*(m+1)/2.
 * @author Georg Fischer, Gregory Morse
 */
public class A255678 extends A054039 {

  /** Construct the sequence. */
  public A255678() {
    super(0, Functions.TRIANGULAR::z);
  }
}
