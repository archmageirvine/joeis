package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091109 Number of occurrences of smallest prime factor in all partitions of n-th composite number: a(n)=A066633(A002808(n), A056608(n)).
 * @author Gregory Morse
 */
public class A091109 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091109() {
    super(1, new A002808(), k -> {
      final long p = Functions.LPF.l(k);
      return Integers.SINGLETON.sum(1, k.longValueExact() / p, j -> Functions.PARTITIONS.z(k.subtract(j * p)));
    });
  }
}
