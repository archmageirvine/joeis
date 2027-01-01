package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A273869 Integers n such that floor(sqrt(n!)) (A055226(n)) is a prime number.
 * @author Gregory Morse
 */
public class A273869 extends FilterSequence {

  /** Construct the sequence. */
  public A273869() {
    super(1, new A000027(), k -> Functions.FACTORIAL.z(k).sqrt().isProbablePrime());
  }
}
