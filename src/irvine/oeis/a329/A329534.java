package irvine.oeis.a329;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A329534 Irregular triangle read by rows: for n &gt;= 1 row n lists the k from [1, 2, ... , n] such that A002378(k-1) = (k-1)*k == 0 (mod n).
 * @author Gregory Morse
 */
public class A329534 extends DivisorRows {

  /** Construct the sequence. */
  public A329534() {
    super(1, 1, n -> LongStream.rangeClosed(1, n)
      .filter(k -> k % (n / Functions.GCD.l(n, k - 1)) == 0).mapToObj(Z::valueOf).toArray(Z[]::new));
  }
}
