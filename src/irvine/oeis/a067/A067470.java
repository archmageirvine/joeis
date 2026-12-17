package irvine.oeis.a067;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067470 Smallest n-digit n-th power.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A067470 extends FiniteSequence {

  private static List<Z> powers(final boolean least) {
    final List<Z> result = new ArrayList<>();
    // Only bases below 10 are possible. Once 9^n is too small, so are all later powers.
    for (int n = 1; Z.NINE.pow(n).compareTo(Z.TEN.pow(n - 1)) >= 0; ++n) {
      for (int k = 1; k < 10; ++k) {
        final Z power = Z.valueOf(k).pow(n);
        if (power.compareTo(Z.TEN.pow(n - 1)) >= 0) {
          result.add(power);
          if (least) {
            break;
          }
        }
      }
    }
    return result;
  }

  protected A067470(final boolean least) {
    super(1, FINITE, powers(least));
  }

  /** Construct the sequence. */
  public A067470() {
    this(true);
  }
}
