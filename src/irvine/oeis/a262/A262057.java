package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.a006.A006997;
import irvine.oeis.triangle.UpperLeftTriangle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A262057 Array based on the Stanley sequence S(0), A005836, by antidiagonals.
 * @author Gregory Morse
 */
public class A262057 extends UpperLeftTriangle {

  private final A006997 mColors = new A006997();
  private final Map<Integer, List<Z>> mColumns = new HashMap<>();
  private Z mPosition = Z.ZERO;

  @Override
  public Z matrixElement(final int n, final int k) {
    final List<Z> column = mColumns.computeIfAbsent(k - 1, j -> new ArrayList<>());
    while (column.size() < n) {
      final int color = mColors.next().intValueExact();
      mColumns.computeIfAbsent(color, j -> new ArrayList<>()).add(mPosition);
      mPosition = mPosition.add(1);
    }
    return column.get(n - 1);
  }

  /** Construct the sequence. */
  public A262057() {
    super(1);
  }
}
