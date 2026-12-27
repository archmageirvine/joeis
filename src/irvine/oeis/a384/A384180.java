package irvine.oeis.a384;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A384180 Irregular triangle read by rows where row n lists the Heinz numbers of all uniform (equal multiplicities) and normal (covering an initial interval) multisets of length n.
 * @author Gregory Morse
 */
public class A384180 extends DivisorRows {

  /** Construct the sequence. */
  public A384180() {
    super(1, 1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = 0; k < d.length; ++k) {
        d[k] = Functions.PRIMORIAL_COUNT.z(d[k]).pow(n / d[k].longValueExact());
      }
      return d;
    });
  }
}
