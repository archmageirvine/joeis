package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A157942 Numbers n divisible by the largest prime &lt;= sqrt(n), A007917(A000196(n)).
 * @author Gregory Morse
 */
public class A157942 extends FilterSequence {

  /** Construct the sequence. */
  public A157942() {
    super(1, new A000027(), k -> k.compareTo(Z.FOUR) >= 0 && k.mod(Functions.PREV_PRIME.z(k.sqrt().add(1))).isZero());
  }
}
