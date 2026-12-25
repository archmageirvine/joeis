package irvine.oeis.a261;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A261231 a(n) = number of steps to reach 0 when starting from k = n and repeatedly applying the map that replaces k with k - (sum of digits in base-3 representation of k).
 * @author Gregory Morse
 */
public class A261231 extends Sequence0 {

  private final List<Z> mValues = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mValues.size();
    final Z value = n == 0 ? Z.ZERO : mValues.get(n - Functions.DIGIT_SUM.i(3, n)).add(1);
    mValues.add(value);
    return value;
  }
}
