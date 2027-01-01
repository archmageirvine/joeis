package irvine.oeis.a383;

import java.util.ArrayDeque;
import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A383320 Lexicographically earliest sequence of distinct terms such that replacing each term k with Fibonacci(k) does not change the succession of digits.
 * @author Gregory Morse
 */
public class A383320 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private final ArrayDeque<Z> mQueue = new ArrayDeque<>();
  private final StringBuilder mDigits = new StringBuilder();

  private Z extend() {
    // When the known digits run out, the rest must match the candidate's own image.
    final Z prefix = mDigits.length() == 0 ? Z.ZERO : new Z(mDigits.toString());
    for (Z scale = Z.ONE; ; scale = scale.multiply(10)) {
      final Z end = prefix.add(1).multiply(scale);
      for (Z k = prefix.multiply(scale); k.compareTo(end) < 0; k = k.add(1)) {
        if (!mUsed.contains(k)) {
          final String fib = Functions.FIBONACCI.z(k).toString();
          final String suffix = k.toString().substring(mDigits.length());
          if (fib.startsWith(suffix) && (fib.length() == suffix.length() || fib.charAt(suffix.length()) != '0')) {
            mDigits.setLength(0);
            mDigits.append(fib.substring(suffix.length()));
            mUsed.add(k);
            return k;
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    // Expand queued Fibonacci images only when their digits are needed.
    for (int len = 1; ; ++len) {
      while (mDigits.length() <= len && !mQueue.isEmpty()) {
        mDigits.append(Functions.FIBONACCI.z(mQueue.removeFirst()));
      }
      if (len >= mDigits.length()) {
        return extend();
      }
      if (mDigits.charAt(len) != '0') {
        final Z k = new Z(mDigits.substring(0, len));
        if (mUsed.add(k)) {
          mDigits.delete(0, len);
          mQueue.add(k);
          return k;
        }
      }
    }
  }
}
