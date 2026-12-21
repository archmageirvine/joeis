package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A327905 FDH numbers of pairwise coprime sets.
 * @author Gregory Morse
 */
public class A327905 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A327905() {
    super(p -> {
      if (p.length <= 1) {
        return p.length == 1 && p[0] == 1;
      }
      for (int j = 1; j < p.length; ++j) {
        for (int k = 0; k < j; ++k) {
          if (Functions.GCD.i(p[j], p[k]) != 1) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
