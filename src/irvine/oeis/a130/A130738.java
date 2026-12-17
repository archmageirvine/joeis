package irvine.oeis.a130;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A130738 Greedy odd Egyptian fraction representation of 1 (without repeats).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A130738 extends FiniteSequence {

  private static List<Z> denominators() {
    final List<Z> result = new ArrayList<>();
    Z num = Z.ONE;
    Z den = Z.ONE;
    Z d = Z.ONE;
    while (!num.isZero()) {
      d = d.add(2).max(den.subtract(1).divide(num).add(1)).setBit(0);
      result.add(d);
      num = num.multiply(d).subtract(den);
      den = den.multiply(d);
    }
    return result;
  }

  /** Construct the sequence. */
  public A130738() {
    super(1, FINITE, denominators());
  }
}
