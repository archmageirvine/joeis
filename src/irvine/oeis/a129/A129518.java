package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A129518 Numbers k &gt; 2 such that k divides (k-2)!! - 1 and (k-3)!! - 1.
 * @author Gregory Morse
 */
public class A129518 extends FilterSequence {

  /** Construct the sequence. */
  public A129518() {
    super(1, new A000027(), k -> k.compareTo(Z.TWO) > 0 && Functions.MULTIFACTORIAL.z(2, k.subtract(2)).mod(k).isOne() && Functions.MULTIFACTORIAL.z(2, k.subtract(3)).mod(k).isOne());
  }
}
