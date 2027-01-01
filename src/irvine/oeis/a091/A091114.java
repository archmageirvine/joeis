package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091114 Number of partitions of n-th composite number containing the smallest prime factor: a(n) = A027293(A002808(n), A056608(n)).
 * @author Gregory Morse
 */
public class A091114 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091114() {
    super(1, new A002808(), k -> Functions.PARTITIONS.z(k.subtract(Functions.LPF.z(k))));
  }
}
