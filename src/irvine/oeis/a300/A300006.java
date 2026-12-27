package irvine.oeis.a300;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A300006 Matrices of the 2 X 2 sandpile group, with matrix [a,b;c,d] encoded as concat(a,b,c,d), leading 0 omitted.
 * @author Georg Fischer, Gregory Morse
 */
public class A300006 extends FiniteSequence {

  enum Output {
    PILE, INDEX, INVERSE
  }

  private static final int IDENTITY = 2222;

  // Add stable configurations, then topple at each unstable vertex.
  private static int sum(final int a, final int b) {
    final int[] cells = new int[4];
    int n = a + b;
    for (int i = 0; i < cells.length; ++i) {
      cells[i] = n % 10;
      n /= 10;
    }
    boolean changed;
    do {
      changed = false;
      for (int i = 0; i < cells.length; ++i) {
        if (cells[i] >= 4) {
          cells[i] -= 4;
          ++cells[i ^ 1];
          ++cells[i ^ 2];
          changed = true;
        }
      }
    } while (changed);
    return 1000 * cells[3] + 100 * cells[2] + 10 * cells[1] + cells[0];
  }

  A300006(final Output output) {
    super(1, FINITE, new Z[0]);
    final List<Integer> piles = new ArrayList<>();
    for (int k = 0; k < 256; ++k) {
      final int n = Integer.parseInt(Integer.toString(k, 4));
      if (sum(n, IDENTITY) == n) {
        piles.add(n);
      }
    }
    for (final int n : piles) {
      if (output == Output.PILE) {
        add(Z.valueOf(n));
      } else {
        for (int j = 0; j < piles.size(); ++j) {
          if (sum(n, piles.get(j)) == IDENTITY) {
            add(Z.valueOf(output == Output.INDEX ? j + 1 : piles.get(j)));
            break;
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A300006() {
    this(Output.PILE);
  }
}
