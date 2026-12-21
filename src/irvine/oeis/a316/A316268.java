package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316268 FDH numbers of connected strict integer partitions.
 * @author Gregory Morse
 */
public class A316268 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316268() {
    super(p -> {
      if (p.length == 0) {
        return false;
      }
      // Grow the connected component in the initial segment of the array.
      int size = 1;
      for (int j = 0; j < size; ++j) {
        for (int k = size; k < p.length; ++k) {
          if (Functions.GCD.i(p[j], p[k]) > 1) {
            final int t = p[k];
            p[k] = p[size];
            p[size++] = t;
          }
        }
      }
      return size == p.length;
    });
  }
}
