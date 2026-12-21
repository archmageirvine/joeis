package irvine.oeis.a381;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A381440 Irregular triangle read by rows where row k is the Look-and-Say partition of the prime indices of n.
 * @author Gregory Morse
 */
public class A381440 extends HeinzWords {

  /** Construct the sequence. */
  public A381440() {
    super(1, p -> {
      final List<Z> row = new ArrayList<>();
      for (int i = 0; i < p.length; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        row.addAll(Collections.nCopies(p[start], Z.valueOf(i - start)));
      }
      row.sort(Collections.reverseOrder());
      return row.toArray(new Z[0]);
    });
  }
}
