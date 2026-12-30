package irvine.oeis.a240;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A240602 Recursive palindromes in base 2: palindromes n where each half of the digits of n is also a recursive palindrome.
 * @author Gregory Morse
 */
public class A240602 extends Sequence1 {

  private final List<List<String>> mRows = new ArrayList<>();
  private int mPos = 0;

  @Override
  public Z next() {
    if (mRows.isEmpty()) {
      mRows.add(List.of("0"));
      mRows.add(List.of("1"));
      return Z.ZERO;
    }
    final int n = mRows.size();
    if (mPos == mRows.get(n - 1).size()) {
      final List<String> row = new ArrayList<>();
      for (final String half : mRows.get(n / 2)) {
        if ((n & 1) == 0) {
          row.add(half + half);
        } else {
          row.add(half + "0" + half);
          row.add(half + "1" + half);
        }
      }
      mRows.add(row);
      mPos = 0;
    }
    return new Z(mRows.get(mRows.size() - 1).get(mPos++));
  }
}
