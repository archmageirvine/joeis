package irvine.oeis.a322;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A322792 Irregular triangle read by rows where T(n,k) = A002110(n/d)^d, where d = A027750(n,k) and A002110(m) is the product of the first m primes.
 * @author Gregory Morse
 */
public class A322792 extends DivisorRows {

  /** Construct the sequence. */
  public A322792() {
    super(1, 1, n -> Arrays.stream(divisors(n)).map(d -> Functions.PRIMORIAL_COUNT.z(n / d.longValueExact()).pow(d.longValueExact())).toArray(Z[]::new));
  }
}
