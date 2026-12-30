package irvine.oeis.a302;

import java.util.Arrays;
import java.util.Comparator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A302170 Irregular triangle T(n,k) read by rows: first row is 1, n-th row (n &gt; 1) lists distinct prime factors of n in decreasing order.
 * @author Gregory Morse
 */
public class A302170 extends DivisorRows {

  /** Construct the sequence. */
  public A302170() {
    super(1, 1, n -> n == 1 ? new Z[] {Z.ONE}
      : Arrays.stream(Jaguar.factor(n).toZArray()).sorted(Comparator.reverseOrder()).toArray(Z[]::new));
  }
}
