package irvine.oeis.a355;

import java.util.Arrays;
import java.util.Comparator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A355079 Irregular triangle read by rows: the first row is 1, and the n-th row (n &gt; 1) lists the factors f of n where n/f is prime (the maximal factors of n.).
 * @author Gregory Morse
 */
public class A355079 extends DivisorRows {

  /** Construct the sequence. */
  public A355079() {
    super(1, 1, n -> n == 1 ? new Z[] {Z.ONE}
      : Arrays.stream(Jaguar.factor(n).toZArray()).sorted(Comparator.reverseOrder()).map(p -> Z.valueOf(n).divide(p)).toArray(Z[]::new));
  }
}
