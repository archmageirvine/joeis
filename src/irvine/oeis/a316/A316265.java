package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.predicate.Predicates;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316265 FDH numbers of strict integer partitions with prime parts.
 * @author Gregory Morse
 */
public class A316265 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316265() {
    super(p -> Arrays.stream(p).allMatch(Predicates.PRIME::is));
  }
}
