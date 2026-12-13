package irvine.oeis.a357;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357186 Take the k-th composition in standard order for each part k of the n-th composition in standard order, then add up everything.
 * @author Gregory Morse
 */
public class A357186 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357186() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.expandParts(p)).sum()));
  }
}
