package irvine.oeis.a363;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.ca.Cellular1DAutomaton;

/**
 * A363343 Array read by ascending antidiagonals: T(n,k) is the value of the k-th cell on the n-th diagonal from the right of rule-30 1-D cellular automaton, when started from a single ON cell, with n, k &gt;= 1.
 * @author Gregory Morse
 */
public class A363343 extends Cellular1DAutomaton {
  private final List<String> mRows = new ArrayList<>(List.of("1"));
  private int mPosition = 0;

  /** Construct the sequence. */
  public A363343() {
    super(1, 30, 1);
  }

  @Override
  public Z next() {
    if (mPosition < 0) {
      computeNextRow();
      mRows.add(toBinaryString());
      mPosition = mGen;
    }
    final int diagonal = mPosition--;
    final String row = mRows.get(mGen - diagonal / 2);
    return row.charAt(row.length() - 1 - diagonal) == '1' ? Z.ONE : Z.ZERO;
  }
}
