package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.predicate.Predicates;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316266 FDH numbers of strict integer partitions with prime parts and prime length.
 * @author Gregory Morse
 */
public class A316266 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316266() {
    super(p -> Predicates.PRIME.is(p.length) && Arrays.stream(p).allMatch(Predicates.PRIME::is));
  }
}
